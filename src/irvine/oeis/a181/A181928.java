package irvine.oeis.a181;

/**
 * A181928 Area A of the triangles such that A, the sides and two medians are integers.
 * @author Gregory Morse
 */
public class A181928 extends A181924 {

  /** Construct the sequence. */
  public A181928() {
    super((a, b, c, s, area) -> (median(a, b, c) > 0 ? 1 : 0)
      + (median(b, c, a) > 0 ? 1 : 0) + (median(c, a, b) > 0 ? 1 : 0) >= 2);
  }
}
