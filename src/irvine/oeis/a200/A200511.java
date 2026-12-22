package irvine.oeis.a200;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A200511 Numbers n with omega(n)=2 and bigomega(n)&gt;2, where omega=A001221=number of distinct prime factors, bigomega=A001222=prime factors counted with multiplicity.
 * @author Gregory Morse
 */
public class A200511 extends FilterSequence {

  /** Construct the sequence. */
  public A200511() {
    super(1, new LambdaSequence(1, Z::valueOf), n ->
      Functions.OMEGA.z(n).equals(Z.valueOf(2)) && (Functions.BIG_OMEGA.z(n).compareTo(Z.valueOf(2)) > 0));
  }
}
