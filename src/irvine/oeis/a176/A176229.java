package irvine.oeis.a176;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A176229 The smaller members p of cousin prime pairs (p,p+4) with a semiprime arithmetic mean p+2.
 * @author Gregory Morse
 */
public class A176229 extends FilterSequence {

  /** Construct the sequence. */
  public A176229() {
    super(1, new LambdaSequence(1, Z::valueOf), n ->
      n.isProbablePrime() && Functions.BIG_OMEGA.z(n.add(2)).equals(Z.valueOf(2)) && n
        .add(4).isProbablePrime());
  }
}
