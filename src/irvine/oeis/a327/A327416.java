package irvine.oeis.a327;

import irvine.math.z.Z;
import irvine.oeis.FilterIndexSequence;
import irvine.oeis.PrependSequence;
import irvine.oeis.a156.A156289;

/**
 * A327416 a(n) = A156289(2*n, n).
 * @author Gregory Morse
 */
public class A327416 extends PrependSequence {

  /** Construct the sequence. */
  public A327416() {
    super(0, new FilterIndexSequence(1, new A156289(), 1, n -> Z.valueOf(2L * n * n)), 1L);
  }
}
