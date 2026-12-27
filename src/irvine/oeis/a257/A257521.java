package irvine.oeis.a257;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a125.A125134;

/**
 * A257521 Odd Brazilian numbers.
 * @author Gregory Morse
 */
public class A257521 extends FilterSequence {

  /** Construct the sequence. */
  public A257521() {
    super(1, new A125134(), Z::isOdd);
  }
}
