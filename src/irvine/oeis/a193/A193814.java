package irvine.oeis.a193;

import irvine.math.function.Functions;
import irvine.oeis.LambdaSequence;

/**
 * A193814 Least k such that n! + k + 1 is a prime.
 * @author Gregory Morse
 */
public class A193814 extends LambdaSequence {

  /** Construct the sequence. */
  public A193814() {
    super(0, n ->
      Functions.NEXT_PRIME.z(Functions.FACTORIAL.z(n)).subtract(Functions.FACTORIAL.z(n)).subtract(1));
  }
}
