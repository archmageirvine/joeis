package irvine.oeis.a134;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a001.A001477;

/**
 * A134468 Numbers n such that 2^n and 3^n have the same leading digit.
 * @author Gregory Morse
 */
public class A134468 extends FilterSequence {

  /** Construct the sequence. */
  public A134468() {
    super(1, new A001477(), k -> Functions.LEADING_DIGIT.i(Z.TWO.pow(k)) == Functions.LEADING_DIGIT.i(Z.THREE.pow(k)));
  }
}
