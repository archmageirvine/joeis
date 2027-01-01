package irvine.oeis.a172;

import irvine.math.z.Z;
import irvine.oeis.PartialProductSequence;
import irvine.oeis.a000.A000009;
import irvine.oeis.triangle.SymmetricSequenceTriangle;

/**
 * A172971 Triangle T(n, k) = c(n) - c(k) - c(n-k), where c(n) = Product_{j=0..n} Partitions(j), read by rows.
 * @author Gregory Morse
 */
public class A172971 extends SymmetricSequenceTriangle {

  /** Construct the sequence. */
  public A172971() {
    super(new PartialProductSequence(0, new A000009()), Z::add, Z::subtract);
  }
}
