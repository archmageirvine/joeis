package irvine.oeis.a111;

/**
 * A111941 Matrix log of triangle A111940, which shifts columns left and up under matrix inverse; these terms are the result of multiplying each element in row n and column k by (n-k)!.
 * @author Gregory Morse
 */
public class A111941 extends A111810 {

  /** Construct the sequence. */
  public A111941() {
    super(new A111940());
  }
}
