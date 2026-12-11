package irvine.oeis.a190;

import irvine.oeis.a045.A045996;
import irvine.oeis.a186.A186434;
import irvine.oeis.transform.PairTransformSequence;

/**
 * A190312 Number of scalene triangles on an n X n grid (or geoboard).
 * @author Gregory Morse
 */
public class A190312 extends PairTransformSequence {

  /** Construct the sequence. */
  public A190312() {
    super(1, new A045996(), new A186434(), (n, t, i) -> t.subtract(i));
  }
}
