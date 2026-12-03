package irvine.oeis.a378;

import irvine.oeis.a000.A000085;
import irvine.oeis.a281.A281097;
import irvine.oeis.transform.PairTransformSequence;

/**
 * A378279 Number of subgroups of S_n isomorphic to S_3, where S_n is the n-th symmetric group.
 * @author Gregory Morse
 */
public class A378279 extends PairTransformSequence {

  /** Construct the sequence. */
  public A378279() {
    // Non-injective maps factor through C_2; each image has six embeddings.
    super(0, new A281097(), new A000085(), (n, hom, involutions) -> hom.subtract(involutions).divide(6));
  }
}
