package irvine.oeis.a131;

import irvine.oeis.CarlitzCompositionTriangle;
import irvine.oeis.CarlitzCompositionTriangle.Mode;

/**
 * A131044 Triangle T(n,k) read by rows: T(n,k) is the number of compositions of n into k parts such that at least two adjacent parts are equal.
 * two adjacent parts are equal.
 * @author Gregory Morse
 */
public class A131044 extends CarlitzCompositionTriangle {

  /** Construct the sequence. */
  public A131044() {
    super(Mode.COMPLEMENT);
  }
}
