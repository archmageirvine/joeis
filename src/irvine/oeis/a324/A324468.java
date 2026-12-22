package irvine.oeis.a324;

import irvine.math.function.Functions;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A324468 a(n) = r(n) + r(n+1) + r(n+2), where r(n) is the ruler sequence A007814.
 * @author Gregory Morse
 */
public class A324468 extends LambdaSequence {

  /** Construct the sequence. */
  public A324468() {
    super(1, n ->
      Integers.SINGLETON.sum(0, 2, k -> Functions.VALUATION.z(Z.valueOf(n).add(k), Z.TWO)));
  }
}
