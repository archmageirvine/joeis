package irvine.oeis.a106;

import irvine.oeis.CarlitzCompositionTriangle;
import irvine.oeis.CarlitzCompositionTriangle.Mode;

/**
 * A106351 Triangle read by rows: T(n,k) = number of compositions of n into k parts such that no two adjacent parts are equal.
 * are equal.
 * @author Gregory Morse
 */
public class A106351 extends CarlitzCompositionTriangle {

  /** Construct the sequence. */
  public A106351() {
    super(Mode.LINEAR);
  }
}
