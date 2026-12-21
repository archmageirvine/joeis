package irvine.oeis.a098;

/**
 * A098377 Left edge T(n,n) or the main diagonal of the triangle A097883.
 * @author Gregory Morse
 */
public class A098377 extends A098376 {

  /** Construct the sequence. */
  public A098377() {
    super((x, y) -> y);
  }
}
