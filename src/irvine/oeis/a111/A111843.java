package irvine.oeis.a111;

/**
 * A111843 Matrix log of triangle A111840, which shifts columns left and up under matrix cube; these terms are the result of multiplying each element in row n and column k by (n-k)!.
 * @author Gregory Morse
 */
public class A111843 extends A111810 {

  /** Construct the sequence. */
  public A111843() {
    super(new A111840());
  }
}
