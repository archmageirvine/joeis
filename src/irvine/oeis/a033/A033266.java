package irvine.oeis.a033;

import irvine.math.LongUtils;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;
import irvine.oeis.a000.A000926;

/**
 * A033266 Numbers n such that every genus of binary quadratic forms of discriminant -4n consists of a single class and the class number h(-4n) = 2.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A033266 extends FiniteSequence {

  /**
   * Construct the sequence.
   * @param h target class number
   */
  protected A033266(final int h) {
    super(1, FINITE, new Z[0]);
    for (final Z n : new A000926().getInitTerms()) {
      if (LongUtils.classNumber(-4 * n.longValueExact()) == h) {
        add(n);
      }
    }
  }

  /** Construct the sequence. */
  public A033266() {
    this(2);
  }
}
