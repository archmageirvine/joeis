package irvine.oeis.a373;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A373878 Row products of A317617.
 * @author Gregory Morse
 */
public class A373878 extends LambdaSequence {

  /** Construct the sequence. */
  public A373878() {
    super(0, n ->
      (n & 1) == 0 ? Z.valueOf(n).pow(3).add((n & 1) == 0 ? n : 1).divide2()
        .pow(n) : Functions.RISING_FACTORIAL.z(Z.valueOf(n).pow(3).add((n & 1) == 0 ? n : 1).divide2(),
        Z.valueOf(n)));
  }
}
