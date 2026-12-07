package irvine.oeis.a293;

import irvine.oeis.CarlitzCompositionTriangle;
import irvine.oeis.CarlitzCompositionTriangle.Mode;

/**
 * A293595 Triangle read by rows: T(n,k) = number of compositions of n into k parts such that no two cyclically adjacent parts are equal.
 * adjacent parts are equal.
 * @author Gregory Morse
 */
public class A293595 extends CarlitzCompositionTriangle {

  /** Construct the sequence. */
  public A293595() {
    super(Mode.CLOSED);
  }
}
