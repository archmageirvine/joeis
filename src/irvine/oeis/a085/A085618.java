package irvine.oeis.a085;

import irvine.oeis.a263.A263626;

/**
 * A085618 Number of self-complementary 2-graphs with n nodes.
 * @author Gregory Morse
 */
public class A085618 extends A263626 {

  /** Construct the sequence. */
  public A085618() {
    // Two-graphs correspond to switching classes of Seidel matrices.
    setOffset(4);
    mN = 3;
  }
}
