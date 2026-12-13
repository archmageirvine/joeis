package irvine.oeis.a205;

import irvine.oeis.BinaryNeighborBlockArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A205186
 * @author Gregory Morse
 */
public class A205186 extends ArraySelector {

  /** Construct the sequence. */
  public A205186() {
    super(1, new BinaryNeighborBlockArray(), 1, 1, n -> new int[] {n, n}, true);
  }
}
