package irvine.oeis.a259;

import irvine.oeis.ConsecutivePartitionRows;

/**
 * A259177 Triangle read by rows T(n,k) in which row n lists the even-indexed terms of n-th row of triangle A237593.
 * @author Gregory Morse
 */
public class A259177 extends ConsecutivePartitionRows {

  /** Construct the sequence. */
  public A259177() {
    super(Mode.EVEN_PATH);
  }
}
