package irvine.oeis.a320;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A320514 Numbers k such that sigma(sigma(k)) &lt; 2*k + 1.
 * @author Gregory Morse
 */
public class A320514 extends FilterSequence {

  /** Construct the sequence. */
  public A320514() {
    super(1, new LambdaSequence(1, Z::valueOf), n ->
      Functions.SIGMA.z(1, Functions.SIGMA.z(1, n)).compareTo(n.multiply(2).add(1)) < 0);
  }
}
