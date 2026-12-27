package irvine.oeis.a303;

import irvine.oeis.a193.A193231;
import irvine.oeis.transform.SubmaskWalk;

/**
 * A303775 Permutation of nonnegative integers: Minimal subset/superset bitmask transform of Blue code, A193231.
 * @author Gregory Morse
 */
public class A303775 extends SubmaskWalk {

  /** Construct the sequence. */
  public A303775() {
    super(new A193231(), false);
  }
}
