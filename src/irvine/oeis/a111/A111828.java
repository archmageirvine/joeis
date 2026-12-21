package irvine.oeis.a111;

/**
 * A111828 Matrix log of triangle A111825, which shifts columns left and up under matrix 6th power; these terms are the result of multiplying each element in row n and column k by (n-k)!.
 * @author Gregory Morse
 */
public class A111828 extends A111810 {

  /** Construct the sequence. */
  public A111828() {
    super(new A111825());
  }
}
