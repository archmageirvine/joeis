package irvine.oeis.a160;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A160934 Numbers k &gt;= 0 such that Sum_{i=1..6} (k+i)^i is prime.
 * @author Gregory Morse
 */
public class A160934 extends FilterSequence {

  /** Construct the sequence. */
  public A160934() {
    super(1, new LambdaSequence(0, Z::valueOf), n ->
      n.add(1).pow(1).add(n.add(2).square()).add(n.add(3).pow(3)).add(n.add(4).pow(4)).add(n.add(5).pow(5))
        .add(n.add(6).pow(6)).isProbablePrime());
  }
}
