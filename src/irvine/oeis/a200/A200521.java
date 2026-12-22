package irvine.oeis.a200;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A200521 Numbers n such that omega(n)=4 but bigomega(n)&gt;4, i.e., having exactly 4 distinct prime factors, but at least one of these with multiplicity &gt; 1.
 * @author Gregory Morse
 */
public class A200521 extends FilterSequence {

  /** Construct the sequence. */
  public A200521() {
    super(1, new LambdaSequence(1, Z::valueOf), n ->
      Functions.OMEGA.z(n).equals(Z.valueOf(4)) && (Functions.BIG_OMEGA.z(n).compareTo(Z.valueOf(4)) > 0));
  }
}
