package irvine.oeis.a332;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;
import irvine.oeis.PrimePowerMergeSequence;
import irvine.oeis.Sequence;
import irvine.oeis.UnionSequence;
import irvine.oeis.a000.A000040;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A332511 Numbers k such that phi(k) == 2 (mod 12), where phi is the Euler totient function (A000010).
 * @author Gregory Morse
 */
public class A332511 extends UnionSequence {

  private static Sequence initial() {
    return new FilterSequence(1, new LambdaSequence(1, k -> k <= 6 ? Z.valueOf(k) : null),
        k -> Functions.PHI.l(k) % 12 == 2);
  }

  private static Sequence powers() {
    return new PrimePowerMergeSequence(new FilterSequence(1, new A000040(), p -> p.mod(12) == 11),
        new LambdaSequence(1, n -> Z.valueOf(n).multiply2()));
  }

  /** Construct the sequence. */
  public A332511() {
    super(initial(), powers(), new SimpleTransformSequence(powers(), Z::multiply2));
  }
}
