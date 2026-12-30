package irvine.oeis.a376;

import irvine.math.z.Z;
import irvine.oeis.FilterPositionSequence;

/**
 * A376384 Numbers k such that there exists at least two m &lt;= k such that both rad(m) | k and m is neither squarefree nor a prime power, i.e., m is in A126706, where rad = A007947.
 * @author Gregory Morse
 */
public class A376384 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A376384() {
    super(1, 1, new A376505(), k -> k.compareTo(Z.ONE) > 0);
  }
}
