package irvine.oeis.a094;

import irvine.math.cr.CR;
import irvine.math.function.Functions;
import irvine.oeis.LambdaSequence;

/**
 * A094899 a(n) = Floor[Exp[(Prime[n]-n*Log[3])/n]].
 * @author Gregory Morse
 */
public class A094899 extends LambdaSequence {

  /** Construct the sequence. */
  public A094899() {
    super(1, n -> CR.valueOf(Functions.PRIME.z(n)).divide(n).exp().divide(3).floor());
  }
}
