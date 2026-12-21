package irvine.oeis.a159;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A159302 Numbers k such that the number of factors on both sides of the equation k + (k+1) = 2k+1 is the same.
 * @author Gregory Morse
 */
public class A159302 extends FilterSequence {

  /** Construct the sequence. */
  public A159302() {
    super(1, new LambdaSequence(1, Z::valueOf), n ->
      Functions.BIG_OMEGA.z(n).add(Functions.BIG_OMEGA.z(n.add(1))).equals(Functions.BIG_OMEGA.z(n
        .multiply(2).add(1))));
  }
}
