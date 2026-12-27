package irvine.oeis.a102;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A102250 Indices of semiprime Ha\u00fcy rhombic dodecahedral numbers.
 * @author Gregory Morse
 */
public class A102250 extends FilterSequence {

  /** Construct the sequence. */
  public A102250() {
    super(1, new LambdaSequence(1, Z::valueOf), n ->
      n.multiply(2).subtract(1).isProbablePrime() && n.square().multiply(8).subtract(n.multiply(14))
        .add(7).isProbablePrime());
  }
}
