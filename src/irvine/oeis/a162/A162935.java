package irvine.oeis.a162;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;
import irvine.oeis.a002.A002182;

/**
 * A162935 Highly composite numbers (A002182) with property that the next highly composite number is more than 3/2 times greater.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A162935 extends FiniteSequence {

  /**
   * Construct the sequence.
   * @param doubling require an exact doubling
   */
  protected A162935(final boolean doubling) {
    super(1, FINITE, new Z[0]);
    final A002182 seq = new A002182();
    Z t = seq.next();
    // For a = v2(t), b = v3(t), considering 3t/2 and 4t/3 gives
    // a <= b+1 and 2b <= a+1. Replacing 5 by 4 and p >= 13 by 12
    // then bounds the remaining factors by 5 * 7 * 11.
    while (t.compareTo(8 * 9 * 5 * 7 * 11) <= 0) {
      final Z next = seq.next();
      if (doubling ? next.equals(t.multiply2()) : next.multiply2().compareTo(t.multiply(3)) > 0) {
        add(t);
      }
      t = next;
    }
  }

  /** Construct the sequence. */
  public A162935() {
    this(false);
  }
}
