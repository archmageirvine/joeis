package irvine.oeis.a111;

/**
 * A111978 Matrix log of triangle A111975, which shifts columns left and up under matrix square; these terms are the result of multiplying each element in row n and column k by (n-k)!.
 * @author Gregory Morse
 */
public class A111978 extends A111810 {

  /** Construct the sequence. */
  public A111978() {
    super(new A111975());
  }
}
