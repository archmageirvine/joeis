package irvine.oeis.a381;

import irvine.math.z.Z;
import irvine.oeis.FilterPositionSequence;

/**
 * A381439 Numbers whose exponent of 2 in their canonical prime factorization is not larger than all the other exponents.
 * @author Gregory Morse
 */
public class A381439 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A381439() {
    super(1, 1, new A381437(), k -> k.compareTo(Z.ONE) > 0);
  }
}
