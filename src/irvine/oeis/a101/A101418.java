package irvine.oeis.a101;

import irvine.math.cr.CR;
import irvine.oeis.LambdaSequence;

/**
 * A101418 Floor of the area of a lens constructed using circular arcs of radius n.
 * @author Gregory Morse
 */
public class A101418 extends LambdaSequence {

  /** Construct the sequence. */
  public A101418() {
    super(1, n -> CR.PI.multiply(4).subtract(CR.THREE.sqrt().multiply(3)).multiply(n).multiply(n).divide(6).floor());
  }
}
