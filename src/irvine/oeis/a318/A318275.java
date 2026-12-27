package irvine.oeis.a318;

import irvine.math.function.Functions;
import irvine.oeis.base.DigitMultisetSelector;

/**
 * A318275 Numbers with digits in nondecreasing order and with multiplicative digital root &gt; 0.
 * @author Gregory Morse
 */
public class A318275 extends DigitMultisetSelector {

  /** Construct the sequence. */
  public A318275() {
    super(1, false, false, "123456789", (digits, sum, product) -> Functions.DIGIT_PRODUCT_ROOT.l(10, product) != 0);
  }
}
