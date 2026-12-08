package irvine.oeis.a302;

import irvine.math.z.Z;
import irvine.oeis.EratosthenesFactorization;
import irvine.oeis.LambdaSequence;

/**
 * A302044 A028234 analog for factorization process based on the sieve of Eratosthenes (A083221).
 * @author Gregory Morse
 */
public class A302044 extends LambdaSequence {

  /** Construct the sequence. */
  public A302044() {
    this(new EratosthenesFactorization());
  }

  private A302044(final EratosthenesFactorization model) {
    super(1, n -> model.discard(Z.valueOf(n), true));
  }
}
