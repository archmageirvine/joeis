package irvine.oeis.a127;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A127484 Numbers k such that A127483(k) = A127483(k+1) - 1.
 * @author Gregory Morse
 */
public class A127484 extends FilterSequence {

  /** Construct the sequence. */
  public A127484() {
    super(1, new LambdaSequence(1, Z::valueOf), n ->
      n.pow(3).add(n.add(1).square()).isProbablePrime() && n.add(1).pow(3).add(n.add(2)
        .square()).isProbablePrime());
  }
}
