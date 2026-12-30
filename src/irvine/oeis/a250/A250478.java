package irvine.oeis.a250;

import irvine.math.function.Functions;
import irvine.oeis.EratosthenesFactorization;
import irvine.oeis.LambdaSequence;

/**
 * A250478 Number of times prime(n) occurs as the least prime factor among numbers 1 .. prime(n)^4: a(n) = A078898(A030514(n)).
 * @author Gregory Morse
 */
public class A250478 extends LambdaSequence {

  /** Construct the sequence. */
  public A250478() {
    this(new EratosthenesFactorization());
  }

  private A250478(final EratosthenesFactorization model) {
    super(1, n -> model.sieveColumn(Math.toIntExact(n), Functions.PRIME.z(n).pow(4)));
  }
}
