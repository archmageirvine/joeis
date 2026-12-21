package irvine.oeis.a352;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A352291 Odd numbers k such that hammingweight(k^2) &lt; hammingweight(k).
 * @author Gregory Morse
 */
public class A352291 extends FilterSequence {

  /** Construct the sequence. */
  public A352291() {
    super(1, new LambdaSequence(0, Z::valueOf), n ->
      n.mod(Z.valueOf(2)).equals(Z.valueOf(1)) && (Z.valueOf(n.bitCount()).compareTo(Z.valueOf(n
        .pow(2).bitCount())) > 0));
  }
}
