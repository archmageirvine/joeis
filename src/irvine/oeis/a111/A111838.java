package irvine.oeis.a111;

/**
 * A111838 Matrix log of triangle A111835, which shifts columns left and up under matrix 8th power; these terms are the result of multiplying each element in row n and column k by (n-k)!.
 * @author Gregory Morse
 */
public class A111838 extends A111810 {

  /** Construct the sequence. */
  public A111838() {
    super(new A111835());
  }
}
