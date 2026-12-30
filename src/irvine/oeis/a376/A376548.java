package irvine.oeis.a376;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.recur.LeastUnusedMultipleSequence;

/**
 * A376548 a(1)=1,a(2)=2. Let p be the smallest prime factor of j=a(n-1), then for n&gt;2 a(n) is the smallest novel multiple of Sopfr(j) if j is in A046363, or of p if it is not.
 * @author Gregory Morse
 */
public class A376548 extends LeastUnusedMultipleSequence {

  /** Construct the sequence. */
  public A376548() {
    super(2);
  }

  @Override
  protected Z select(final Z h, final Z i, final Z j) {
    final Z s = Functions.SOPFR.z(j);
    return multiple(!Predicates.PRIME.is(j) && Predicates.PRIME.is(s) ? s : Functions.LPF.z(j));
  }
}
