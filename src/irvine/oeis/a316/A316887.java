package irvine.oeis.a316;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A316887 Numbers k whose partition numbers have more than k nontrivial divisors.
 * @author Gregory Morse
 */
public class A316887 extends FilterSequence {

  /** Construct the sequence. */
  public A316887() {
    super(1, new LambdaSequence(1, Z::valueOf), n -> Functions.SIGMA.z(0, Functions.PARTITIONS.z(n)).compareTo(n.add(2)) > 0);
  }
}
