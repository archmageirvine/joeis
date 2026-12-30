package irvine.oeis.a104;

import irvine.math.function.Functions;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a099.A099204;

/**
 * A104177 A variation on Flavius's sieve (A000960): Start with the natural numbers; at the k-th sieving step, remove every f-th term of the sequence remaining after the (k-1)-st sieving step, where f is the (k+2)-nd Fibonacci number, f=F(k+2); iterate.
 * @author Gregory Morse
 */
public class A104177 extends LambdaSequence {

  /** Construct the sequence. */
  public A104177() {
    super(1, n -> A099204.survivor(n, k -> Functions.FIBONACCI.z(k + 2)));
  }
}
