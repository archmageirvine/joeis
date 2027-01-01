package irvine.oeis.a119;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A119496 Numbers k such that 2^k, 3^k, 5^k and 7^k have even digit sum.
 * @author Gregory Morse
 */
public class A119496 extends FilterSequence {

  /** Construct the sequence. */
  public A119496() {
    super(1, new A000027(), k -> Functions.DIGIT_SUM.z(Z.TWO.pow(k)).isEven() && Functions.DIGIT_SUM.z(Z.THREE.pow(k)).isEven() && Functions.DIGIT_SUM.z(Z.FIVE.pow(k)).isEven() && Functions.DIGIT_SUM.z(Z.SEVEN.pow(k)).isEven());
  }
}
