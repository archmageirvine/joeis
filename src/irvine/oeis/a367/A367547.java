package irvine.oeis.a367;

import irvine.math.function.Functions;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A367547 Euclid's triangle A217831 represented as binary numbers.
 * @author Gregory Morse
 */
public class A367547 extends LambdaSequence {

  /** Construct the sequence. */
  public A367547() {
    super(0, n ->
      Integers.SINGLETON.sum(0, n, i -> Functions.GCD.z(Z.valueOf(n),
        Z.valueOf(i)).equals(Z.ONE) ? Z.valueOf(10).pow(i) : Z.ZERO));
  }
}
