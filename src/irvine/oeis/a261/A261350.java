package irvine.oeis.a261;

import irvine.oeis.ConsecutivePartitionRows;

/**
 * A261350 Triangle read by rows T(n,k) which is the mirror of A237591.
 * @author Gregory Morse
 */
public class A261350 extends ConsecutivePartitionRows {

  /** Construct the sequence. */
  public A261350() {
    super(Mode.MIRROR);
  }
}
