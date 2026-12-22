package irvine.oeis.a286;

import irvine.math.function.Functions;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A286901 Sum of the numbers from prevprime(n) to n.
 * @author Gregory Morse
 */
public class A286901 extends LambdaSequence {

  /** Construct the sequence. */
  public A286901() {
    super(3, n ->
      Integers.SINGLETON.sum(Functions.PREV_PRIME.z(Z.valueOf(n)).longValueExact(), n, i -> Z.valueOf(i)));
  }
}
