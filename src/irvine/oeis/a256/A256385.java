package irvine.oeis.a256;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A256385 Numbers n such that 2n^2+2n+1, 3n^2+6n+5, 6n^2+30n+55 are all composite.
 * @author Gregory Morse
 */
public class A256385 extends FilterSequence {

  /** Construct the sequence. */
  public A256385() {
    super(1, new LambdaSequence(2, Z::valueOf), n ->
      (!n.square().multiply(2).add(n.multiply(2)).add(1).isProbablePrime()) && (!n.square().multiply(3).add(n
        .multiply(6)).add(5).isProbablePrime()) && (!n.square().multiply(6).add(n.multiply(30))
        .add(55).isProbablePrime()));
  }
}
