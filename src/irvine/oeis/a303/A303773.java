package irvine.oeis.a303;

import irvine.oeis.a003.A003961;
import irvine.oeis.transform.SubmaskWalk;

/**
 * A303773 Permutation of nonnegative integers constructed with a greedy algorithm producing either-subset-or-superset-mask type of walk in binary lattice (see comments for the exact definition).
 * @author Gregory Morse
 */
public class A303773 extends SubmaskWalk {

  /** Construct the sequence. */
  public A303773() {
    super(new A003961(), true);
  }
}
