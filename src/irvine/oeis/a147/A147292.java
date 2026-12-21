package irvine.oeis.a147;

import irvine.oeis.a001.A001519;
import irvine.oeis.triangle.Eigentriangle;

/**
 * A147292 Eigentriangle.
 * @author Gregory Morse
 */
public class A147292 extends Eigentriangle {

  /** Construct the sequence. */
  public A147292() {
    super(0, new A001519(), Input.COLUMN);
  }
}
