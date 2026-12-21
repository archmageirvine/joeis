package irvine.oeis.a187;

import irvine.math.function.Functions;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A187780 Sum_{k=0..n} Lucas(k)^(n-k).
 * @author Gregory Morse
 */
public class A187780 extends LambdaSequence {

  /** Construct the sequence. */
  public A187780() {
    super(0, n ->
      Integers.SINGLETON.sum(0, n, k -> Functions.LUCAS.z(k).pow(Z.valueOf(n).subtract(k))));
  }
}
