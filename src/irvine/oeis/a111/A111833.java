package irvine.oeis.a111;

/**
 * A111833 Matrix log of triangle A111830, which shifts columns left and up under matrix 7th power; these terms are the result of multiplying each element in row n and column k by (n-k)!.
 * @author Gregory Morse
 */
public class A111833 extends A111810 {

  /** Construct the sequence. */
  public A111833() {
    super(new A111830());
  }
}
