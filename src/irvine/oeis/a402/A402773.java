package irvine.oeis.a402;

import irvine.oeis.RecordPositionSequence;
import irvine.oeis.a398.A398608;

/**
 * A402773 The record positions of A398608.
 * @author Sean A. Irvine
 */
public class A402773 extends RecordPositionSequence {

  /** Construct the sequence. */
  public A402773() {
    super(1, 4, new A398608());
  }
}
