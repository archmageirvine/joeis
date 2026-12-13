package irvine.oeis.a385;

import irvine.oeis.base.BinaryIndexRunRank;

/**
 * A385816 The number k such that the k-th composition in standard order lists the maximal anti-run lengths of the binary indices of n. Standard composition number of row n of A384877.
 * @author Gregory Morse
 */
public class A385816 extends BinaryIndexRunRank {

  /** Construct the sequence. */
  public A385816() {
    super(Mode.ANTIRUN);
  }
}
