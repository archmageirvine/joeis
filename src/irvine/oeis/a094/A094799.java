package irvine.oeis.a094;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;
import irvine.oeis.a014.A014778;

/**
 * A094799 First term of a run of 10 consecutive numbers such that for each m in the 10-tuple exactly m 1's are used in writing out all numbers 1 through m.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A094799 extends FiniteSequence {

  protected A094799(final int length) {
    super(1, FINITE, new Z[0]);
    final A014778 seq = new A014778();
    Z first = seq.next();
    while (first != null) {
      int count = 1;
      Z next;
      while (first.add(count).equals(next = seq.next())) {
        ++count;
      }
      if (count == length) {
        add(first);
      }
      first = next;
    }
  }

  /** Construct the sequence. */
  public A094799() {
    this(10);
  }
}
