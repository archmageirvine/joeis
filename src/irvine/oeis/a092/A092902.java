package irvine.oeis.a092;

import irvine.math.cr.CR;
import irvine.math.function.Functions;
import irvine.oeis.LambdaSequence;

/**
 * A092902 Round(prime(n)/log[10](prime(n))).
 * @author Gregory Morse
 */
public class A092902 extends LambdaSequence {

  /** Construct the sequence. */
  public A092902() {
    super(1, n -> CR.valueOf(Functions.PRIME.z(n)).divide(CR.valueOf(Functions.PRIME.z(n)).log10()).round());
  }
}
