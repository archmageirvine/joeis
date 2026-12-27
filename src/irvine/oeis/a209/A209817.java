package irvine.oeis.a209;

import irvine.oeis.a161.A161407;

/**
 * A209817 Number of partitions of 3n in which every part is &lt;n.
 * @author Gregory Morse
 */
public class A209817 extends A161407 {

  /** Construct the sequence. */
  public A209817() {
    super(1, n -> Math.multiplyExact(3, n), n -> n - 1);
  }
}
