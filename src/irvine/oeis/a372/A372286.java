package irvine.oeis.a372;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a371.CollatzBinaryExpansion;

/**
 * A372286 a(n) = number of terms of A086893 that are in the interval [n, A371094(n)].
 * @author Gregory Morse
 */
public class A372286 extends LambdaSequence {

  /** Construct the sequence. */
  public A372286() {
    super(0, k -> CollatzBinaryExpansion.interval(Z.valueOf(k)));
  }
}
