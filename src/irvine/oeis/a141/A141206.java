package irvine.oeis.a141;

/**
 * A141206 Let sequences X and Y consist of the least positive integers such that 2X+Y is the complement of X and X+Y is the complement of Y, starting with X(1)=1 and Y(1)=1; then this sequence equals Y, while X=A141204, 2X+Y=A141205 and X+Y=A141207.
 * @author Gregory Morse
 */
public class A141206 extends A141204 {

  /** Construct the sequence. */
  public A141206() {
    super((x, y) -> y);
  }
}
