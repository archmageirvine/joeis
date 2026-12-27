package irvine.oeis.a318;

import irvine.math.function.Functions;
import irvine.oeis.base.DigitMultisetSelector;

/**
 * A318273 Numbers with digits in nondecreasing order such that additive and multiplicative digital roots coincide.
 * @author Gregory Morse
 */
public class A318273 extends DigitMultisetSelector {

  /** Construct the sequence. */
  public A318273() {
    super(1, false, true, "123456789", (digits, sum, product) -> Functions.DIGIT_SUM_ROOT.l(10, sum) == Functions.DIGIT_PRODUCT_ROOT.l(10, product));
  }
}
