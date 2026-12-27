package irvine.oeis.a018;

/**
 * A018889 Numbers whose shortest representation as a sum of positive cubes requires exactly 8 cubes.
 * @author Sean A. Irvine
 * @author Gregory Morse
 */
public class A018889 extends A018888 {

  /** Construct the sequence. */
  public A018889() {
    super((n, k) -> k == 8);
  }
}
